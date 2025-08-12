"use strict";

const tallyStats = (...stats) => {
  let re = {};
  stats.map(d => d.split("\n").forEach(p => (p = p.split(" "), p[0] in re ? void 0 : re[p[0]] = [0, 0], re[p[0]][0] += +p[2], re[p[0]][1] += +p[5])));
  return Object.entries(re).map(p => [p[1],p[0]]).sort((a, b) => b[0][0] - a[0][0]).map(p => `${p[1]} » ${p[0][0]} messages containing ${p[0][1]} words`).join("\n");
}

console.log(tallyStats(
// Day 1
`Toad » 590 messages containing 2857 words
Oshin » 542 messages containing 3960 words
Dice » 284 messages containing 1927 words
Trisha » 262 messages containing 1585 words
Maomao » 239 messages containing 1826 words
Kyle » 204 messages containing 1113 words
Snek » 193 messages containing 1108 words
Yoyo » 154 messages containing 743 words
Oscar » 138 messages containing 868 words
Bird » 123 messages containing 820 words
Brandon » 119 messages containing 913 words
Mari » 97 messages containing 392 words
Esther » 81 messages containing 433 words
Alice » 47 messages containing 273 words
Plerion » 39 messages containing 179 words
Avi » 11 messages containing 123 words`,

// Day 2
`Oshin » 630 messages containing 5079 words
Alice » 616 messages containing 4037 words
Trisha » 552 messages containing 3526 words
Kyle » 396 messages containing 2008 words
Dice » 396 messages containing 3125 words
Snek » 376 messages containing 2946 words
Maomao » 350 messages containing 3340 words
Bird » 135 messages containing 1029 words
Oscar » 108 messages containing 563 words
Yoyo » 77 messages containing 421 words
Esther » 69 messages containing 541 words
Brandon » 65 messages containing 503 words
Mari » 44 messages containing 239 words
Avi » 5 messages containing 118 words`));