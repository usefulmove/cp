const similarPairs = (words: string[]): number => {
  const essence = (s: string): string => [... new Set(s)].sort().join("");
  const essenceMap = words.map(essence);

  const countPairs = (() => {
    let count = 0;
    for (const [i, essa] of essenceMap.entries()) {
      for (const essb of essenceMap.slice(i + 1)) {
        (essa === essb) ? count++ : {};
      }
    }
    return () => count;
  })();

  return countPairs();
};
