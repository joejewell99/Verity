import {useEffect, useState} from 'react';
import {api} from './api';
import Demonstration from './Demonstration';
import FindingDetails from './FindingDetails';
import SourceViewer from './SourceViewer';
import type {Example, Analysis} from './types';

type Stage = 'Explore' | 'Analyse' | 'Simulate';
const stages: Stage[] = ['Explore', 'Analyse', 'Simulate'];
export default function App() {
  const [examples, setExamples] = useState<Example[]>([]), [selected, setSelected] = useState('');
  const [stage, setStage] = useState<Stage>('Explore');
  const [analyses, setAnalyses] = useState<Record<string, Analysis>>({});
  const [busy, setBusy] = useState(''), [error, setError] = useState(''), [line, setLine] = useState(1);
  useEffect(() => {
    api<Example[]>('/examples').then(items => {setExamples(items); setSelected(items[0]?.id ?? '');}).catch(e => setError(e.message));
  }, []);
  const example = examples.find(e => e.id === selected), analysis = analyses[selected];
  const label = (id: string) => `Implementation ${String.fromCharCode(65 + examples.findIndex(e => e.id === id))}`;
  const analysed = analysis?.status === 'COMPLETED';
  const source = (item: Example, findings = false) => <section className="panel source"><div className="panel-title"><b><span className="file-icon" aria-hidden="true">⌘</span>{item.filename}</b><span>{label(item.id)} / Python</span></div><SourceViewer example={item} findings={findings ? analyses[item.id]?.findings ?? [] : []} line={line}/></section>;
  function select(id: string) {setSelected(id); setLine(1); setError('');}
  async function run(kind: 'analysis') {
    const id = selected; setBusy(kind); setError('');
    try {
      if (kind === 'analysis') {const result = await api<Analysis>('/analysis/' + id, 'POST', example?.sourceHash); setAnalyses(prev => ({...prev, [id]: result}));}
    } catch (e) {setError(e instanceof Error ? e.message : String(e));} finally {setBusy('');}
  }
  return <>
    <div className="layout"><aside><div className="rail-heading"><span className="eyebrow">WORKSPACE</span><span className="rail-index">01</span></div><h2>Purchase History Dataset Example</h2><div className="rail-section-label">IMPLEMENTATIONS</div><div className="example-list">{examples.map((e, index) => <button className={'example ' + (selected === e.id ? 'selected' : '')} aria-pressed={selected === e.id} key={e.id} disabled={!!busy} onClick={() => select(e.id)}><span className="example-letter">{String.fromCharCode(65 + index)}</span><span>{label(e.id)}</span></button>)}</div></aside>
    <main>{error && <div role="alert" className="error">{error}</div>}{example ? <><div className="workspace-heading"><div className="workspace-breadcrumb">Investigations <span>/</span> Purchase History Dataset Example <span>/</span> {label(selected)}</div><div className="title-row"><h1>Look closer.</h1><span className="investigation-number">INVESTIGATION 01</span></div></div>
      <nav className="stages" aria-label="Investigation stages">{stages.map((item, index) => <button key={item} aria-current={stage === item ? 'step' : undefined} className={stage === item ? 'active' : ''} onClick={() => {setStage(item); setLine(1);}}><span className="step-number">0{index + 1}</span><span className="step-label">{item}<small>{["Read the source", "Find possible weaknesses", "Observe the outcome"][index]}</small></span><span className="step-arrow" aria-hidden="true">↗</span></button>)}</nav>
      <div className="stage-heading"><div className="eyebrow">0{stages.indexOf(stage) + 1} / {stage.toUpperCase()}</div><h2>{{Explore: 'Start with your own observations', Analyse: 'Discover the issue', Simulate: 'Picture yourself as the attacker'}[stage]}</h2></div>
      {stage === 'Explore' && <div className="explore-workbench"><section className="task-brief"><div className="reading-prompt"><span className="eyebrow">AS YOU READ</span><p>Can you spot any vulnerabilities straight away?</p></div><button onClick={() => setStage('Analyse')}>Continue to code check <span aria-hidden="true">→</span></button></section><div className="editor-column">{source(example)}<div className="editor-caption"><span>Original source · Read only</span><span>Inspect first. Analyse when ready.</span></div></div></div>}
      {stage === 'Analyse' && <><div className="intro action-row analysis-action"><button disabled={!!busy} onClick={() => run('analysis')}>{busy === 'analysis' ? 'Checking code…' : 'Perform analysis'}</button></div><div className="code-grid">{source(example, true)}<section className="panel findings" aria-live="polite"><div className="panel-title"><b>What the check found</b></div>{busy === 'analysis' ? <p role="status">Checking this implementation. This can take a few minutes.</p> : analysis?.status === 'FAILED' ? <p className="error">The code check failed. {analysis.errorMessage}</p> : analysed ? <><p className={analysis.findings.length ? 'finding-alert' : 'finding-alert finding-clear'}>{<span aria-hidden="true"><svg width="10" height="10" viewBox="0 0 10 10" fill="currentColor"><circle cx="5" cy="5" r="4"/></svg></span>}{analysis.findings.length === 0 ? '0 vulnerabilities detected.' : `${analysis.findings.length} potential ${analysis.findings.length === 1 ? 'vulnerability' : 'vulnerabilities'} detected.`}</p>{analysis.findings.map(f => <FindingDetails key={f.id} finding={f} example={example} navigate={setLine}/>)}{analysis.findings.length === 0 && <p className="finding-caveat">No findings from this check does not establish security.</p>}<button className="explore-why" onClick={() => setStage('Simulate')}>Explore why?</button></> : <p>Findings will appear after you choose “Perform analysis”.</p>}</section></div></>}
      {stage === 'Simulate' && <Demonstration key={selected} example={example}/>}
    </> : <p role="status">{error ? 'The examples could not be loaded. Check the application connection and reload.' : 'Loading examples…'}</p>}</main></div></>;
}
