from pathlib import Path
import re,subprocess
for src in ['model','reverse']:
 text=Path(src+'.puml').read_text()
 lines=['digraph G {','graph[ranksep=0.85,nodesep=.6,splines=polyline];node[shape=record,fontname="DejaVu Sans",fontsize=12,style=filled,fillcolor="#eff5f8",color="#23405a"];edge[fontname="DejaVu Sans",fontsize=11,labeldistance=1.8,color="#23405a"]']
 for a,n,body in re.findall(r'(abstract )?class (\w+) \{([^}]+)\}',text):
  rows=[i.strip() for i in body.strip().splitlines()]
  rows=[i.replace("<",r"\<").replace(">",r"\>") for i in rows]
  fields='\\l'.join(i for i in rows if '(' not in i)
  ops='\\l'.join(i for i in rows if '(' in i)
  lines.append(n+' [label="{'+a+n+'|'+fields+'\\l'+('|'+ops+'\\l' if ops else '')+'}"];')
 for line in text.splitlines():
  if '<|--' in line:lines.append(line.replace('<|--','->')+' [dir=back,arrowtail=empty];')
  if ' : ' in line:
   x,l,t,r,y,_,role=line.split()
   opt={'*--':'dir=back,arrowtail=diamond','o--':'dir=back,arrowtail=odiamond','-->':'arrowhead=vee'}[t]
   lines.append(f'{x}->{y}[{opt},taillabel={l},headlabel={r},label="{role}"];')
 Path(src+'.dot').write_text('\n'.join(lines+['}']))
for f in Path('.').glob('*.dot'):
 subprocess.run(['dot','-Tpng','-Gdpi=190',str(f),'-o',f.stem+'.png'],check=True)
