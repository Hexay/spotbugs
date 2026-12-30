public class UselessFloatArray {
    public void onlyWritten() {
        float[] array = new float[2];
        array[0] = 1f;
        array[1] = 2f;
    }

    public void readBackIntoItself() {
        float[] array = new float[2];
        array[0] = 1f;
        array[1] = array[0];
    }

    public float elementReturned(float value) {
        float[] array = new float[2];
        array[0] = value;
        return array[0];
    }

    public void elementStoredInParameter(float[] target, float value) {
        float[] array = new float[2];
        array[0] = value;
        target[0] = array[0];
    }

    public float[] arrayReturned() {
        float[] array = new float[2];
        array[0] = 1f;
        return array;
    }
}
