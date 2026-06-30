package statements;
public enum DataType {

    INT(Integer.class),
    STRING(String.class),
    FLOAT(Float.class),
    BOOLEAN(Boolean.class);

    private final Class<?> javaType;

    DataType(Class<?> javaType) {
        this.javaType = javaType;
    }

    public Class<?> getJavaType(){
        return this.javaType;
    }

    public boolean isCompatible(Object value) {
        if (value == null) {
            return false;
        }
        return javaType.isInstance(value);
    }

    public static DataType fromString(String type) {
        return DataType.valueOf(type.toUpperCase());
    }
}