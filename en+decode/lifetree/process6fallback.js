// PART 6
const fs = require("fs");
const fsp = fs.promises;

const nq = require('@inquirer/prompts')

async function run() {
  
  let data;
  
  try {
    data = await fsp.readFile("sorted.json", "utf-8");
  } catch (e) {
    console.log(e);
    return;
  }
  
  data = JSON.parse(data);
  
  const reqFallbacks = fs.createWriteStream("wordsNeedsFallbacksLower.txt");
  
  i = 0;
  for (let word of data) {
    if (!("defs" in word) || word.defs.length == 0) {
      delete word.defs;
      
      let wordSt = word.word; // word String
      
      reqFallbacks.write(wordSt.toLowerCase() + "\n")
      
      let fallback = "";
      // fallback = await nq.input({
      //   message: "fallback for " + wordSt + ":",
      //   default: wordSt.endsWith("ED")? wordSt.slice(0, -2): wordSt.endsWith("S")? wordSt.slice(0, -1): "",
      //   validate: ans => ans === "" || data.find(n => n.word === ans.toUpperCase())?.defs?.length > 0,
      // });
    }
  }
  
  reqFallbacks.end();
}

run();