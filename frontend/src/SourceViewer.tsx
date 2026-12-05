import {useEffect,useRef} from 'react';
import Editor,{loader} from '@monaco-editor/react';
import * as monaco from 'monaco-editor';
import EditorWorker from 'monaco-editor/esm/vs/editor/editor.worker?worker';
import type {Example,Finding} from './types';
(self as unknown as {MonacoEnvironment:object}).MonacoEnvironment={getWorker:()=>new EditorWorker()};
loader.config({monaco});
export default function SourceViewer({example,findings,line}:{example:Example;findings:Finding[];line:number}) {
  const editor=useRef<monaco.editor.IStandaloneCodeEditor>();
  const decorations=useRef<monaco.editor.IEditorDecorationsCollection>();
  const update=()=>{
    decorations.current?.clear();
    decorations.current=editor.current?.createDecorationsCollection(findings.filter(f=>f.file===example.filename).map(f=>({range:new monaco.Range(f.startLine,1,f.endLine,1),options:{isWholeLine:true,className:'finding-line',glyphMarginClassName:'finding-glyph',hoverMessage:{value:f.description}}})));
  };
  useEffect(update,[findings,example]);
  useEffect(()=>{editor.current?.revealLineInCenter(line);editor.current?.setPosition({lineNumber:line,column:1});},[line]);
  return <Editor height="490px" language="python" theme="vs-dark" path={example.id+'/'+example.filename} value={example.sourceCode} options={{readOnly:true,minimap:{enabled:false},fontSize:14,glyphMargin:true,scrollBeyondLastLine:false,automaticLayout:true}} onMount={e=>{editor.current=e;update();}}/>;
}
