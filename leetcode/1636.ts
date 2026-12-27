const frequencySort = (nums: number[]): number[] => {
  const map: Map<number, number> = nums.reduce((acc, n) => {
      (acc.get(n) === undefined)
        ? acc.set(n, 1)
        : acc.set(n, acc.get(n) + 1);
      return acc;
    },
    new Map(),
  );

  const sorted: number[][] = [...map].sort((a, b) => {
    return (a[1] !== b[1])
      ? a[1] - b[1]
      : b[0] - a[0];
  });

  return sorted
    .map((a) => Array(a[1])
    .fill(a[0]))
    .flat();
};
