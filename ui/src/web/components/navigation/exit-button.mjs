import { accessCall } from "../../access-call.mjs";
import { AcsButton } from "../acs-templates/input/acs-button.mjs";

export class ExitButton extends AcsButton {
    action() {
        super.action();
        accessCall("exit-app")
    }
}
customElements.define("exit-button", ExitButton);
