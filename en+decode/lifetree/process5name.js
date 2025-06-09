// PART 5
const fs = require("fs");
const fsp = fs.promises;
const { tokenize } = require("./tokenize.js")

async function run() {
  let data;
  
  try {
    data = await fsp.readFile("sorted.json", "utf-8");
  } catch (e) {
    console.log(e);
    return;
  }
  
  data = JSON.parse(data);
  
  let names = {};
  
  for (let word of data) {
    if (!("defs" in word)) {
      continue;
    }
    for (let def of word.defs) {
      for (let token of tokenize(def[1])) {
        let upper = token.toUpperCase();
        if (!(upper in names)) {
          names[upper] = [];
        }
        if (!names[upper].includes(token)) {
          if (names[upper].length > 0) {
            console.log(upper, token, names[upper]);
          }
          names[upper].push(token);
        }
      }
    }
  }
  
  fs.writeFile("names.json", JSON.stringify(names), err => {
    if (err) {
      console.error(err);
    }
  });
}

run();