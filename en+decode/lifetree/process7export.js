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
  
  const WORDS = fs.createWriteStream('export_words2.txt');
  const DEFS = fs.createWriteStream('export_defs2.txt');
  
  for (let word of data) {
    WORDS.write(word.word + "\n");
    if ("defs" in word) {
      let type = "";
      
      for (let def of word.defs) {
        if (def[0] !== type) {
          type = def[0];
          DEFS.write(
            type === "Noun" ? "@n" :
            type === "Verb" ? "@v" :
            type === "Adverb" ? "@d" :
            type === "Adjective" ? "@j" :
            (console.log(type), "@x")
          );
        }
        DEFS.write(def[1] + "#");
      }
    }
    DEFS.write("\n");
  }
  
  WORDS.end();
  DEFS.end();
}

run();