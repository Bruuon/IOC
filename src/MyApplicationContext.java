import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class MyApplicationContext {
    private Map<Class<?>, Object> singletonPool = new HashMap<>();

    public MyApplicationContext(Class<?>... componentClasses) throws Exception {
        for (Class<?> clazz : componentClasses) {
            if(clazz.isAnnotationPresent(MyComponent.class)){
                Object instance = clazz.getDeclaredConstructor().newInstance();
                singletonPool.put(clazz, instance);
                System.out.println("容器创建了 Bean: " + clazz.getSimpleName());
            }
        }

        for(Object bean : singletonPool.values()){
            injectDependencies(bean);
        }
    }

    private void injectDependencies(Object bean) throws Exception {
        Class<?> clazz = bean.getClass();
        for(Field field : clazz.getDeclaredFields()) {
            if(field.isAnnotationPresent(MyAutowired.class)){
                Class<?> fieldType = field.getType();
                Object dependency = singletonPool.get(fieldType);
                field.setAccessible(true);
                field.set(bean, dependency);
                System.out.println("给 " + clazz.getSimpleName()
                        + " 的 " + field.getName() + " 字段注入了 " + fieldType.getSimpleName());
            }
        }
    }

    @SuppressWarnings("unchecked")
    public <T> T getBean(Class<T> clazz) {
        return (T) singletonPool.get(clazz);
    }
}
