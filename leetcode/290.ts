const wordPattern = (pattern: string, s: string): boolean => {
  const parr: string[] = pattern.split('');
  const sarr: string[] = s.split(' ');

  if (parr.length !== sarr.length) return false;

  return isIsomorphic(parr, sarr);
};

const isIsomorphic = (s: string[], t: string[]): boolean => {
  const mapStoT: Map<string, string> = new Map();
  const mapTtoS: Map<string, string> = new Map();

  for (let i = 0; i < s.length; i += 1) {
    const sChar = s[i];
    const tChar = t[i];

    if (mapStoT.has(sChar) && mapStoT.get(sChar) !== tChar) return false;
    if (mapTtoS.has(tChar) && mapTtoS.get(tChar) !== sChar) return false;

    mapStoT.set(sChar, tChar);
    mapTtoS.set(tChar, sChar);
  }

  return true;
};
