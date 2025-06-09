// PART 3
// (then manually added)
const { log } = require("console");
const fs = require("fs");
const fsp = fs.promises;

async function run() {
  let data;
  
  try {
    data = await fsp.readFile("raw.json", "utf-8");
  } catch (e) {
    console.log(e);
    return;
  }
  
  data = JSON.parse(data);
  
  let pos = {}; // part of speech
  
  for (let prop in data) {
    for (let prop2 in data[prop].defs) {
      let def = data[prop].defs[prop2];
      if (!(def[0] in pos)) {
        pos[def[0]] = 0;
      }
      pos[def[0]]++;
    }
  }
  log(pos);
}

run();