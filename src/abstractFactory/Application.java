package abstractFactory;

public class Application {
    private Button button;
    private TextField textField;
    private Checkbox checkbox;
    public Application(UIComponentFactory factory){
        this.button = factory.createButton();
        this.textField = factory.createTextField();
        this.checkbox = factory.createCheckbox();
    }
    public void renderUI() {
        button.render();
        textField.render();
        checkbox.render();
    }
}
