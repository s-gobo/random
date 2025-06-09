// PART 7
const fs = require("fs");
const fsp = fs.promises;

async function run() {
  let data;
  
  try {
    data = await fsp.readFile("sorted.json", "utf-8");
  } catch (e) {
    console.log(e);
    return;
  }
  
  data = JSON.parse(data);
  
  const WORDS = fs.createWriteStream('export_words.txt');
  const DEFS = fs.createWriteStream('export_defs.txt');
  
  for (let word of data) {
    WORDS.write(word.word + "\n");
    if ("defs" in word) {
      for (let def of word.defs) {
        DEFS.write(def[1] + "#");
      }
    }
    DEFS.write("\n");
  }
  
  WORDS.end();
  DEFS.end();
}

run();