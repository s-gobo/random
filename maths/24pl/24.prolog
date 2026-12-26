% operators
op(add).
op(sub).
op(mul).
op(div).
op(from).
op(thof).

display(add, X, Y, [X, "+", Y]).
display(sub, X, Y, [X, "-", Y]).
display(mul, X, Y, [X, "*", Y]).
display(div, X, Y, [X, "/", Y]).
display(from, X, Y, [Y, "-", X]).
display(thof, X, Y, [Y, "/", X]).

eval(add, X, Y, R) :- R is X + Y.
eval(sub, X, Y, R) :- R is X - Y.
eval(mul, X, Y, R) :- R is X * Y.
eval(from, X, Y, R) :- R is Y - X.
eval(div, X, Y, R) :-
    Y \= 0,
    Y \= 0.0,
    R is X / Y.
eval(thof, X, Y, R) :-
    X \= 0,
    X \= 0.0,
    R is Y / X.

way([24], []).
way(List, [Display | Path]) :-
    mem(X, List, Pre1, Post1),
    mem(Y, Post1, Pre2, Post2),
    eval(Op, X, Y, Res),
    display(Op, X, Y, Display),
    join([Pre1, Pre2, Post2], L),
    way([Res | L], Path).

mem(Elem, [Elem | Post], [], Post).
mem(Elem, [Head | List], [Head | Pre], Post) :-
    mem(Elem, List, Pre, Post).
join([], []).
join([[] | Lists], Re) :-
    join(Lists, Re).
join([[Elem | List] | Lists], [Elem | Re]) :-
    join([List | Lists], Re).