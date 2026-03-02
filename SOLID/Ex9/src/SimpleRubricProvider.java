public class SimpleRubricProvider implements RubricProvider {
    @Override
    public Rubric get() {
        return new Rubric();
    }
}