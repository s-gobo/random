// PART 4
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
  
  let sorted = [];
  
  for (let word in data) {
    data[word].word = word;
    
    let cnt = data[word].count;
    
    let i = 0;
    while (i < sorted.length && cnt < sorted[i].count) {
      i++;
    }
    
    sorted.splice(i, 0, data[word]);
  }
  
  fs.writeFile("sorted.json", JSON.stringify(sorted), err => {
    if (err) {
      console.error(err);
    }
  });
}

run();