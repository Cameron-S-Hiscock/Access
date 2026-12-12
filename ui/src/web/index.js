console.log("Begin loading index");

import { accessCall } from "./access-call.mjs";
window.accessCall = accessCall;
import "./styles/acs-style-provider.mjs";
import "./components/components.js";

console.log("Index loaded");
