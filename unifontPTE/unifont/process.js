const fs = require("fs");

fs.readFile('unifont-16.0.02.hex.txt', 'utf8', (err, data) => {
  if (err) {
    console.error(err);
  }
  
  let map = hexCodeToChar(data);
  // stripHead(data);
  // stripHeadCompress3(data, map);
  // upperwarn(data);
});

function write(name, data) {
  fs.writeFile(name, data, err => {
    if (err) {
      console.error(err);
    }
  });
}

function hexCodeToChar(data) {
  data = data.split("\n");
  for (let i = 0; i < data.length; i++) {
    data[i] = data[i].split(":")[0];
    data[i] = String.fromCharCode(parseInt(data[i], 16));
    if (data[i] == "\n") {
      data[i] = "\\n";
    } else if (data[i] == "\r") {
      data[i] = "\\r";
    }
  }
  let str = data.join("");
  // write("charNoNL.txt", str);
  return data;
}

function stripHead(data) {
  data = data.split("\n");
  for (let i = 0; i < data.length; i++) {
    data[i] = data[i].split(":")[1];
  }
  data = data.join("\n");
  write("unifont.txt", data);
}

function upperwarn(data) {
  let warn = "";
  let lower = "";
  data = data.split("\n");
  for (let i = 0; i < data.length; i++) {
    let char = String.fromCharCode(parseInt(data[i].split(":")[0], 16));
    if (char.toLowerCase() != char) {
      warn += char;
      lower += char.toLowerCase();
    }
  }
  write("upper.txt", warn);
  write("lower.txt", lower);
}

function stripHeadCompress3(data, map) {
  data = data.split("\n");
  for (let i = 0; i < data.length; i++) {
    data[i] = data[i].split(":")[1];
    let bits = "";
    for (let j = 0; j < data[i].length; j += 32) {
      for (let k = j; k < j + 30; k += 3) {
        let num = parseInt(data[i].substring(k, k + 3), 16) + 32;
        if (num >= map.length) {
          throw new Error("arrayindexoutofboundsexeption: charcode overflow");
        }
        bits += map[num];
      }
      let num = parseInt(data[i].substring(j + 30, j + 32), 16) + 32;
      bits += map[num];
    }
    data[i] = bits;
  }
  data = data.join("\n");
  write("unifontBase3Compressed.txt", data);
}

function stripHeadCompressSpaces(data, map) {
  data = data.split("\n");
  for (let i = 0; i < data.length; i++) {
    data[i] = data[i].split(":")[1];
    let bits = "";
    let spaces = 0;
    for (let j = 0; j < data[i].length; j += 2) {
      let num = parseInt(data[i].substring(j, j + 2), 16) + 32;
      if (num == 32) {
        spaces++;
        continue;
      }
      if (num >= map.length) {
        throw new Error("arrayindexoutofboundsexeption: charcode overflow");
      }
      if (spaces > 0) {
        if (spaces == 1) {
          bits += " ";
        } else {
          bits += map[spaces + 290];
        }
        spaces = 0;
      }
      bits += map[num];
    }
    if (spaces > 0) {
      if (spaces == 1) {
        bits += " ";
      } else {
        bits += map[spaces + 290];
      }
    }
    data[i] = bits;
  }
  data = data.join("\n");
  write("unifontSpaceCompressed.txt", data);
}