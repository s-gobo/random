"use strict";

const readline = require('node:readline/promises');
const { stdin: input, stdout: output } = require('node:process');

const rl = readline.createInterface({ input, output });

(async () => {
  const word = (await rl.question("Enter initial word: ")).toUpperCase();
  const guess = word.split("").map(l => ({ letter: l, found: false}));
  const guessedLetters = [];
  let numWrong = 0;
  
  // give spaces for free
  // (otherwise will stay empty, spaces can't be guessed)
  if (false) {
    guess.forEach(l => {
      if (l.letter === " ") {
        l.found = true;
      }
    });
  }
  
  // punctuation is given for free
  guess.forEach(l => {
    if (!" ABCDEFGHIJKLMNOPQRSTUVWXYZ".includes(l.letter)) {
      l.found = true;
    }
  });
  
  const print = () => {
    const head = numWrong > 0 ? " O " : "   ";
    const body =
      numWrong > 3 ? "/|\\" : 
      numWrong > 2 ? "/| "  :
      numWrong > 1 ? " | "  : "   ";
    const feet =
      numWrong > 5 ? "/ \\" :
      numWrong > 4 ? "/  "  : "   "
    
    let history = [[], []];
    const offset = Math.max(0, guessedLetters.length - 22);
    for (let i = 0; i < 22; i++) {
      history[i < 11 ? 0 : 1].push(
        i < guessedLetters.length ? guessedLetters[i + offset] : " ");
    }
    history = history.map(n => n.join(" "));
    
    let progress = "";
    for (let i = 0; i < guess.length; i++) {
      progress += i === 0 ? "" : " ";
      progress += guess[i].found ? guess[i].letter : "_";
    }
    
    progress = " ".repeat((39 - progress.length) / 2) + progress;
    progress += " ".repeat((39 - progress.length));
    
    console.log(
    `┌──────────`+ `──────┬────────────────────────┐\n` +
    `│    ┌───┐ `+ `      │ Letters guessed:       │\n` +
    `│    │  ${head}      │                        │\n` +
    `│    │  ${body}      │ ` + history[0]    + `  │\n` +
    `│    │  ${feet}      │                        │\n` +
    `│    │     `+ `      │ ` + history[1]    + `  │\n` +
    `│ ───┴─────`+ `──    │                        │\n` +
    `├──────────`+ `──────┴────────────────────────┤\n` +
    `│ ` + progress                            + ` │\n` +
    `└──────────`+ `───────────────────────────────┘`);
  };
  
  const getLetter = async () => {
    let re = (await rl.question("Guess a letter: ")).charAt(0).toUpperCase();
    while (!"ABCDEFGHIJKLMNOPQRSTUVWXYZ".includes(re) || re.length !== 1) {
      re = (await rl.question("Guess A LETTER please: ")).charAt(0).toUpperCase();
    }
    return re;
  };
  
  const tryLetter = letter => {
    if (guessedLetters.includes(letter)) {
      guessedLetters.push(letter);
      return true;
    }
    guessedLetters.push(letter);
    let re = false;
    guess.forEach(l => {
      if (l.letter == letter) {
        l.found = true;
        re = true;
      }
    })
    return re;
  };
  
  while (1) {
    print();
    if (tryLetter(await getLetter())) {
      if (guess.every(l => l.found == true || l.letter == " ")) {
        break;
      }
    } else {
      numWrong++;
      if (numWrong > 5) {
        break;
      }
    }
  }
  
  print();
  
  rl.close();
})();