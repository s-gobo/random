// PART 2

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
    data = await fsp.readFile("raw.json", "utf-8");
  } catch (e) {
    console.log(e);
    return;
  }
  
  data = JSON.parse(data);
  
  
  
}

run();