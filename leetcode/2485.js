/**
 * @param {number} n
 * @return {number}
 */
const pivotInteger = (n) => {
  if (n <= 1) return n;
  for (let a = 0; a < n; a++) {

    let sum_a = 0;
    for (let i = 1; i <= a; i++) {
      sum_a += i;
    }

    let sum_n = 0;
    for (let i = a; i <= n; i++) {
      sum_n += i;
    }

    switch (Math.sign(sum_a - sum_n)) {
      case 0: return a;
      case 1: return -1;
    }
  }
  return -1;
};
