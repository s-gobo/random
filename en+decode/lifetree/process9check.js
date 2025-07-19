// PART 9
// dw about part 8

const fs = require("fs");
const fsp = fs.promises;

async function run() {
  let data;
  
  try {
    data = await fsp.readFile("export_defs2.txt", "utf-8");
  } catch (e) {
    console.log(e);
    return;
  }
  
  data = data.split("\n");
  data.pop();
  
  data.forEach(v => {
    if (v.length > 300) {
      console.log(v, v.length);
    }
  });
  
}

run();