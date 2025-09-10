const wordsPerMsg = stats => {
  let words = 0, msg = 0;
  stats = stats.split("\n").map(p => (p = p.split(" "), words += +p[5], msg += +p[2], [p[0], p[2], p[5]]));
  stats.push(["AVERAGE", msg, words]);
  return stats.sort((a, b) => (a[2] / a[1] - b[2] / b[1])).map(p => `${p[0]} » ${p[2] / p[1]} words per message`).join("\n");
}