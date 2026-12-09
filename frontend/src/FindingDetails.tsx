import type {Example, Finding} from './types';

const plainText = (text: string) => text.replace(/\[([^\]]+)\]\(\d+\)/g, '$1');

export default function FindingDetails({finding, navigate}: {
  finding: Finding; example: Example; navigate: (line: number) => void;
}) {
  return <article>
    <h3>{finding.ruleId === 'py/sql-injection' ? 'User input reaches a SQL query' : finding.title}</h3>
    <p>{plainText(finding.description)}</p>
    {finding.explanation && <><h4>Why this matters</h4><p>{finding.explanation}</p></>}
    <button className="link" onClick={() => navigate(finding.startLine)}>View the database operation · line {finding.startLine}</button>
    <details><summary>CodeQL details</summary>
      <p>{finding.title}</p><p>{finding.ruleId} · Reported level: {finding.severity} · {finding.file}:{finding.startLine}</p>
      {finding.dataFlowSteps.length ? <ol>{finding.dataFlowSteps.map((step, index) => <li key={index}>
        <button className="link" onClick={() => navigate(step.startLine)}>Line {step.startLine}: {step.message}</button>
      </li>)}</ol> : <p>CodeQL did not supply an input path.</p>}
    </details>
  </article>;
}
