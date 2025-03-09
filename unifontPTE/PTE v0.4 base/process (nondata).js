const fs = require("fs");

fs.readFile('..\\unifont\\unifontSpaceCompressed.txt', 'utf8', (err, data) => {
  if (err) {
    console.error(err);
  }
  jsonify(data);
});

function write(name, data) {
  fs.writeFile(name, data, err => {
    if (err) {
      console.error(err);
    }
  });
}

function jsonify(data) {
  data = data.split("\n");
  console.log(data.at(-1));
  console.log(JSON.parse(JSON.stringify(data)).at(-1));
  write("project2.json", PRE + JSON.stringify(data) + POST);
}