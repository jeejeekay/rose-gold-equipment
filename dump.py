import sys, re
mapfile, classes = sys.argv[1], [l.strip() for l in open('classes.txt') if l.strip()]
cur = None; out = {c: [] for c in classes}
for line in open(mapfile):
    if line.startswith('#'): continue
    if not line.startswith(' '):
        name = line.split(' -> ')[0]; cur = name if name in out else None
        continue
    if cur:
        l = re.sub(r'^\s*\d+:\d+:', '', line.strip()); l = re.sub(r' -> \S+$', '', l)
        if 'lambda$' in l or '$$' in l or l.startswith('void <clinit>'): continue
        out[cur].append(l)
for c in classes:
    print('### ' + c + ('' if out[c] else '  (MISSING)'))
    for l in out[c]: print('   ' + l)
