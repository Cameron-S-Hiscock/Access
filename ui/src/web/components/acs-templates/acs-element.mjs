export class AcsElement extends HTMLElement {
    static template = null;
    #initialized = false;

    constructor() {
        super();
        this.attachShadow({ mode: "open" });
    }

    static #compile(cls) {
        if(!Object.hasOwn(cls, "_compiled")) {
            const t = document.createElement("template");
            t.innerHTML = cls.template ?? "";
            cls._compiled = t;
        }
        return cls._compiled;
    }

    connectedCallback() {
        if(!this.##initialized) {
            const tpl = AcsElement.#compile(this.constructor);
            this.shadowRoot.replaceChildren(tpl.content.cloneNode(true));
            this.render(this.shadowRoot);
            this.#initialized = true;
        }
        this.onConnected();
    }

    disconnectedCallback() {
        this.onDisconnected();
    }

    render(root) {}
    onConnected() {}
    onDisconnected() {}
    action() {}
}
customElements.define("acs-element", AcsElement);
