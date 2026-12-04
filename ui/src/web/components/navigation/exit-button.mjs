import { accessCall } from "../../access-call.mjs";
import { AcsButton } from "../acs-templates/input/acs-button.mjs";

export class ExitButton extends AcsButton {
    static template = AcsButton.template + `
        <style></style>
    `;

    render(root) {
        super.render(root);
    }

    onConnected() {
        super.onConnected();
    }

    onDisconnected() {
        super.onDisconnected();
    }

    action() {
        super.action();
        accessCall("exit-app")
    }
}
customElements.define("exit-button", ExitButton);
