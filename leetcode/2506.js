/**
 * @param {string[]} words
 * @return {number}
 */
const similarPairs = (words) => {
  const essence = (s) => [... new Set(s)].sort().join("");
  const essenceMap = words.map(essence);

  const countPairs = (() => {
    let count = 0;
    for ([i, essa] of essenceMap.entries()) {
      for (essb of essenceMap.slice(i + 1)) {
        (essa === essb) ? count++ : {};
      }
    }
    return () => count;
  })();

  return countPairs();
};
