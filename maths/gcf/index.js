const gcfHL = (higher, lower) => {
  let mod = higher % lower;
  if (mod == 0) {
    return lower;
  }
  return gcfHL(lower, mod);
}

const gcf2 = (a, b) => {
  if (a > b) {
    return gcfHL(a, b);
  } else {
    return gcfHL(b, a);
  }
}

// positive integers only!
const gcf = (...ns) => {
  if (ns.length == 0) {
    return 1;
  }
  
  if (ns.length == 1) {
    return ns[0];
  }
  
  let re = gcf2(ns[0], ns[1]);
  for (let i = 3; i < ns.length; i++) {
    if (re == 1) {
      return 1;
    }
    re = gcf2(ns[i], re);
  }
  return re;
}

const lcm = (...ns) => {
  if (ns.length == 0) {
    return 1;
  }
  if (ns.length == 1) {
    return ns[0];
  }
  
  let product = 1;
  for (n of ns) {
    product *= n;
  }
  
  return product / gcf(...ns);
}

console.log(gcf(99, -22, 44, 110));

console.log(lcm(99, -22, 44, 110));
