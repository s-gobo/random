const wordsPerMsg = stats => {
  stats = stats.split("\n");
  stats = stats.map(p => p.split(" "));
  stats = stats.map(p => [p[0], p[2], p[5]]);
  let words = 0, msg = 0;
  for (let p of stats) {
    words += +p[2];
    msg += +p[1];
  }
  stats.push(["AVERAGE", msg, words]);
  stats = stats.sort((a, b) => (a[2] / a[1] - b[2] / b[1]));
  stats = stats.map(p => `${p[0]} » ${p[2] / p[1]} words per message`);
  return stats.join("\n");
}

console.log(wordsPerMsg(
`Alice » 430 messages containing 2360 words
Toad » 314 messages containing 1550 words
Collin » 239 messages containing 1349 words
Snek » 186 messages containing 897 words
Maomao » 167 messages containing 1533 words
Trisha » 122 messages containing 738 words
Esther » 100 messages containing 518 words
Aarav » 81 messages containing 529 words
Kyle » 79 messages containing 383 words
Rose » 61 messages containing 330 words
Brandon » 46 messages containing 466 words
Mari » 28 messages containing 110 words
Xelaa » 23 messages containing 110 words
Lynnie » 21 messages containing 119 words
Nikitha » 15 messages containing 56 words
Oscar » 6 messages containing 32 words`));