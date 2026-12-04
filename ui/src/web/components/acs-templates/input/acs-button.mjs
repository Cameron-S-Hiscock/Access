import { AcsElement } from "../acs-element.mjs";

export class AcsButton extends AcsElement {
    static template = `
        <style></style>
        <button><slot></slot></button>
    `;

    #button;
    #onClick = () => this.action();

    render(root) {
        this.#button = root.querySelector("button");
    }

    onConnected() {
        this.#button.addEventListener("click", this.#onClick);
    }

    onDisconnected() {
        this.#button.removeEventListener("click", this.#onClick);
    }

    action() {
        this.dispatchEvent(new CustomEvent("acs-press", { bubbles: true, composed: true }));
    }
}
customElements.define("acs-button", AcsButton);
