# howToFlip.md

How to solve the flip game, for any number of stones!

Solved 7/23/25.  
This document written 1/9/26

## What is the Flip Game

Start with $n$ black stones and $n$ white stones in zebra pattern (alternating colors), like this:

```
WBWBWB
```

Every turn, you may select two adjacent stones two move. Those two stones can move into any two adjacent spaces, and they leave spaces where they were. For example, I move the second to last pair of stones to the end:

```
WBWBWB
WBW  BBW
```

As you can see, there are now spaces where the stones used to be, and the stones are now at the end.

Next, I move the first pair of stones to the space.

```
WBWBWB
WBW  BBW
  WWBBBW
```

The goal of the game is to result in a a row of $n$ black stones and $n$ white stones after $n$ moves.

To do that for 3, the last move is to move the first pair to the end:

```
WBWBWB
WBW  BBW
  WWBBBW
    BBBWWW
```

This solves it for $n=3$.

Note that for $0\le n<3$ there are no solutions.

Note that for every solution, doing the moves in the same order but from the other side (eg starting with the black side) is also a solution. I will call the pair of solutions that are the same from either side "solution pairs".

Note that for $n\ge7$, there are multiple possible solution pairs. See [Appendix 1](A).

Try to solve it on your own first, then continue reading the solution.

## The Audrey Conjecture

I showed my friend (at that time) Audrey, and she conjectured a solution. You can find it and me testing it in `AudreyConjecture.java`.

## Solution

Here on out, I will use X and O, with the understanding that they can be white and black or black and white for a solution pair.

To understand this solution, consider the solution for $n=4$.

```
  XOXOXOXO
OXXOXOX  O
OXXO  XXOO
O  OXXXXOO
OOOOXXXX
```

Suppose that the brackets represent some amount of XO pairs:

```
  XOXO[XOXOXO]XOXO
OXXOXO[XOXOXO]X  O
OXXO  [XOXOXO]XXOO
OXXO[OOOXXX]  XXOO
O  O[OOOXXX]XXXXOO
OOOO[OOOXXX]XXXX
```

Great! Now the final step is to fill in the solution from `__[XOXOXO]` to `[OOOXXX]__`!

We can do that with our the above solution for $n=4$ or any of the below solutions: (Note $n=3$ doesn't work because it requres two spaces.)

### 5

```
  XOXOXOXOXO
OXXOXOXOX  O
OXXO  XOXXOO
OXXOOXX  XOO
O  OOXXXXXOO
OOOOOXXXXX
```

### 6
```
  XOXOXOXOXOXO
OXXOXOXOXOX  O
OXXOXOXO  XXOO
OXX  OXOOXXXOO
OXXOOOX  XXXOO
O  OOOXXXXXXOO
OOOOOOXXXXXX
```

### 7
```
  XOXOXOXOXOXOXO
OXXOXOXOX  OXOXO
OXXOXO  XXOOXOXO
OXXOXOOXXXOOX  O
OXXO  OXXXOOXXOO
OXXOOOOXXX  XXOO
O  OOOOXXXXXXXOO
OOOOOOOXXXXXXX
```

## Final Answer

1. Move last "OX" not breaking pair

1. Move first "XO" not breaking pair

1. Solve "inside" by:

    1. Repeat step 1 and 2 until the "inside"&nbsp;'s $n<8$.
    
    1. Then solve "inside".
    
    1. Repeat step 4 and 5 until 

1. Move any "XX" on LS of "inside"

1. Move any "OO" on RS except for last, except on last.

## Appendix A: Number of solutions

For $n\ge7$, there are multiple solutions. I have run a modified version of `Flipper.java`, `Flipper no Sol.java`, to determine the number of solutions for up to $n=12$. ($n=13$ doesn't run.)

Here's a table of the number of solutions that I've found:

$n$ | Solutions | Solution Pairs
:-: | :-------: | :------------:
0 | 0 | 0
1 | 0 | 0
2 | 0 | 0
3 | 2 | 1
4 | 2 | 1
5 | 2 | 1
6 | 2 | 1
7 | 8 | 4
8 | 32 | 16
9 | 64 | 32
10 | 192 | 96
11 | 864 | 432
12 | 5184 | 2592

[A]: #appendix-a-number-of-solutions