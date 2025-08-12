"use strict";

const tallyStats = (...stats) => {
  let cnt = {};
  stats.map(d => d.split("\n").forEach(p => (p = p.split(" "), p[0] in cnt ? void 0 : cnt[p[0]] = [0, 0], cnt[p[0]][0] += +p[2], cnt[p[0]][1] += +p[5])));
  return stats.at(-1).split("\n").map(p => p.split(" ")[0]).map(p => `${p} » ${cnt[p][0]} messages containing ${cnt[p][1]} words`).join("\n");
}

console.log(tallyStats(

// day 1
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

// day 2
`Alice » 148 messages containing 1156 words
Oshin » 126 messages containing 855 words
Kyle » 100 messages containing 523 words
Snek » 50 messages containing 975 words
Yoyo » 44 messages containing 236 words
Maomao » 28 messages containing 144 words
Bird » 27 messages containing 155 words
Brandon » 25 messages containing 190 words
Trisha » 19 messages containing 175 words
Oscar » 9 messages containing 39 words
Mari » 8 messages containing 27 words
Esther » 0 messages containing 0 words
Avi » 0 messages containing 0 words
Dice » 0 messages containing 0 words`,

));