/**
 * @param {string} s
 * @param {string[]} words
 * @return {boolean}
 */
const isPrefixString = (s, words) => {
  let pref = "";
  for (let i = 0; i < words.length; i += 1) {
    pref = pref + words[i];
    if (pref === s) {
      return true;
    }
  }
  return false;
};
