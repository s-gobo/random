// PART 1

const fs = require("fs");
const fsp = fs.promises;

function tokenize(str = "") {
  let re = [];
  let word = "";
  
  /** to tell if a ' is for quote or apostrophe */
  let inQuote = false;
  
  for (let i = 0; i < str.length; i++) {
    let ch = str[i];
    
    if (/[a-zA-Z]/.test(ch) || ch == "'" && !inQuote) {
      word += ch;
    } else {
      if (word != "") {
        re.push(word);
        word = "";
      }
      
      if (ch == "'") {
        inQuote = false;
      } else if (ch == "`") {
        inQuote = true;
      }
    }
  }
  if (word != "") {
    re.push(word);
  }
  return re;
}

async function run() {
  let data;
  
  try {
    data = await fsp.readFile("github_nightblade9_simple-english-dictionary_processed_merged.json", "utf-8");
  } catch (e) {
    console.log(e);
    return;
  }
  
  data = JSON.parse(data);
  
  
  let stack = ["life"];
  let raw = {};
  
  while (stack.length > 0) {
    let target = stack.pop().toUpperCase();
    if (target in raw) {
      raw[target].count++;
      continue;
    }
    
    raw[target] = {count: 1};
    // console.log(target);
    
    let entry = data[target];
    if (entry == undefined) {
      // console.log(" no such word");
      continue;
    }
    let defs = entry.MEANINGS;
    
    raw[target].defs = defs;
    
    for (let def of defs) {
      let mean = def[1];
      // console.log(":", mean);
      
      let words = tokenize(mean);
      // console.log(words);
      stack.push(...words);
    }
  }
  
  fs.writeFile("raw.json", JSON.stringify(raw), err => {
    if (err) {
      console.error(err);
    }
  });
  
}

run();