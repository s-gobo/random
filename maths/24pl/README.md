# 24pl

24pl is an app I made to solve the 24 puzzle game.

date: 12/26/2026

# game

The game consists of the following:

You are given 4 numbers.

You may pick two numbers and combine them together
using addition, subtraction, multiplication, or division.

You must do this until all numbers are combined.

The object of the game is to end with only the number 24.

# setup

24pl runs on prolog. Download [swipl](https://www.swi-prolog.org/) or
another prolog runtime environment ro run it. The rest of this guide
uses swipl.

After installation, navigate to this directory and run

```sh
swipl
```

load the file with
```
?- [24].
```

The main entry point is `way/2` which checks if there is a way to
make 24 with the given numbers.

- the first parameter is a list of numbers
- the second parameter is the way to make 24 with them

# example

to check if there's a way to get 24 with
the numbers 3, 4, 103, and 1:

- the list is `[3, 4, 103, 1]`
- the path is a variable `Path`

run
```prolog
way([3, 4, 103, 1], Path).
```

you will get
```
Path = [[103, "-", 3], [100, "/", 4], [25, "-", 1]]
```

meaning:

- subtract 3 from 103
- divide 100 by 4
- subtract 1 from 25

if there are multiple paths, press `;` (semicolon) to get
the next generated path

it would say false if there are no more paths

# terminal output
The following is the terminal paste of setting up
and running `24pl` with the following inputs:

- 3, 4, 103, 1 (1 path)
- 1, 3, 5, 10 (many paths)
- 10, 10, 10, 10 (no paths)

```
> swipl
Welcome to SWI-Prolog (threaded, 64 bits, version 10.0.2)
SWI-Prolog comes with ABSOLUTELY NO WARRANTY. This is free software.
Please run ?- license. for legal details.

For online help and background, visit https://www.swi-prolog.org
For built-in help, use ?- help(Topic). or ?- apropos(Word).

?- [24].
true.

?- way([3, 4, 103, 1], Path).
Path = [[103, "-", 3], [100, "/", 4], [25, "-", 1]] ;
false.

?- way([1, 3, 5, 10], Path).
Path = [[1, "+", 5], [3, "*", 10], [30, "-", 6]] ;
Path = [[1, "-", 10], [3, "*", 5], [15, "-", -9]] ;
Path = [[10, "-", 1], [3, "*", 5], [15, "+", 9]] ;
Path = [[3, "*", 5], [15, "-", 1], [14, "+", 10]] ;
Path = [[3, "*", 5], [1, "-", 15], [10, "-", -14]] ;
Path = [[3, "*", 5], [15, "+", 10], [25, "-", 1]] ;
Path = [[3, "*", 5], [1, "-", 10], [15, "-", -9]] ;
Path = [[3, "*", 5], [10, "-", 1], [9, "+", 15]] ;
Path = [[3, "*", 10], [30, "-", 1], [29, "-", 5]] ;
Path = [[3, "*", 10], [30, "-", 5], [25, "-", 1]] ;
Path = [[3, "*", 10], [1, "+", 5], [30, "-", 6]] ;
false.

?- way([10,10,10,10], Path).
false.
```