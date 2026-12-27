/**
 * @param {string} pattern
 * @param {string} s
 * @return {boolean}
 */
const wordPattern = (pattern, s) => {
  const sarr = s.split(' ');

  if (pattern.length !== sarr.length) {
    return false;
  }

  return isIsomorphic(pattern, sarr);
};

const isIsomorphic = (s, t) => {
  const mapStoT = new Map();
  const mapTtoS = new Map();

  for (let i = 0; i < s.length; i += 1) {
    const sChar = s[i];
    const tChar = t[i];

    if (mapStoT.has(sChar) && mapStoT.get(sChar) !== tChar) {
      return false;
    }
    if (mapTtoS.has(tChar) && mapTtoS.get(tChar) !== sChar) {
      return false;
    }

    mapStoT.set(sChar, tChar);
    mapTtoS.set(tChar, sChar);
  }

  return true;
};
