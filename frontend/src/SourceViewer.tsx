import {useEffect,useRef} from 'react';
import Editor,{loader} from '@monaco-editor/react';
import * as monaco from 'monaco-editor/esm/vs/editor/editor.api';
import 'monaco-editor/esm/vs/basic-languages/python/python.contribution';
import EditorWorker from 'monaco-editor/esm/vs/editor/editor.worker?worker';
import type {Example,Finding} from './types';
(self as unknown as {MonacoEnvironment:object}).MonacoEnvironment={getWorker:()=>new EditorWorker()};
loader.config({monaco});
monaco.editor.defineTheme('verity-charcoal', {
  base: 'vs-dark', inherit: true,
  rules: [
    {token: 'comment', foreground: '979797', fontStyle: 'italic'},
    {token: 'keyword', foreground: 'D7A080'},
    {token: 'string', foreground: 'C9B8A8'},
    {token: 'number', foreground: 'CFB68C'},
  ],
  colors: {
    'editor.background': '#202020', 'editor.foreground': '#DCDCDC',
    'editorLineNumber.foreground': '#909090', 'editorLineNumber.activeForeground': '#DADADA',
    'editor.lineHighlightBackground': '#292929', 'editor.selectionBackground': '#454545',
    'editorIndentGuide.background1': '#363636', 'editorCursor.foreground': '#D49A76',
  },
});
export default function SourceViewer({example,findings,line}:{example:Example;findings:Finding[];line:number}) {
  const editor=useRef<monaco.editor.IStandaloneCodeEditor>();
  const decorations=useRef<monaco.editor.IEditorDecorationsCollection>();
  const update=()=>{
    decorations.current?.clear();
    decorations.current=editor.current?.createDecorationsCollection(findings.filter(f=>f.file===example.filename).map(f=>({range:new monaco.Range(f.startLine,1,f.endLine,1),options:{isWholeLine:true,className:'finding-line',glyphMarginClassName:'finding-glyph',hoverMessage:{value:f.description}}})));
  };
  useEffect(update,[findings,example]);
  useEffect(()=>{editor.current?.revealLineInCenter(line);editor.current?.setPosition({lineNumber:line,column:1});},[line]);
  return <Editor height="540px" language="python" theme="verity-charcoal" path={example.id+'/'+example.filename} value={example.sourceCode} options={{readOnly:true,minimap:{enabled:false},fontSize:13,lineHeight:23,fontFamily:"Consolas, monospace",padding:{top:18,bottom:18},renderLineHighlight:"none",overviewRulerLanes:0,hideCursorInOverviewRuler:true,glyphMargin:true,scrollBeyondLastLine:false,automaticLayout:true}} onMount={e=>{editor.current=e;update();}}/>;
}
