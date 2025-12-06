import { THROW_CCE2g6jy02ryeudk as THROW_CCE } from '../kotlin-kotlin-stdlib/kotlin/hacks.mjs';
import { Unit_instance28fytmsmm6r23 as Unit_instance } from '../kotlin-kotlin-stdlib/kotlin/Unit.mjs';
//region block: imports
//endregion
//region block: pre-declaration
//endregion
function helloJs() {
  var tmp = document.querySelector('h1');
  var h1 = tmp instanceof HTMLElement ? tmp : THROW_CCE();
  h1.addEventListener('click', helloJs$lambda);
}
function helloJs$lambda(it) {
  window.alert('Hello, World!');
  return Unit_instance;
}
//region block: exports
export {
  helloJs as helloJs3mhy0slpk5jtd,
};
//endregion

//# sourceMappingURL=HelloJs.mjs.map
