import { AcsElement } from "../acs-element.mjs";

export class AcsText extends AcsElement {
    #type = "p";
    static template = `
        <style></style>
        <p><slot></slot></p>
    `;

    constructor(constructorType = "p") {
        super();
        this.#type = constructorType;
        switch(this.#type) {
            case "h1":
                this.template = `
                    <style></style>
                    <h1><slot></slot></h1>
                `;
            case "h2":
                this.template = `
                    <style></style>
                    <h2><slot></slot></h2>
                `;
            case "h3":
                this.template = `
                    <style></style>
                    <h1><slot></slot></h3>
                `;
            case "h4":
                this.template = `
                    <style></style>
                    <h4><slot></slot></h4>
                `;
            case "h5":
                this.template = `
                    <style></style>
                    <h5><slot></slot></h5>
                `;
            case "h6":
                this.template = `
                    <style></style>
                    <h6><slot></slot></h6>
                `;
            default:
                this.template = `
                    <style></style>
                    <p><slot></slot></p>
                `;
        }
    }

    #text;

    render(root) {
        switch(this.#type) {
            case "h1":
                this.#text = root.querySelector("h1");
            case "h2":
                this.#text = root.querySelector("h2");
            case "h3":
                this.#text = root.querySelector("h3");
            case "h4":
                this.#text = root.querySelector("h4");
            case "h5":
                this.#text = root.querySelector("h5");
            case "h6":
                this.#text = root.querySelector("h6");
            default:
                this.#text = root.querySelector("p");
        }
    }
}
//customElements.define("acs-text", AcsText);

