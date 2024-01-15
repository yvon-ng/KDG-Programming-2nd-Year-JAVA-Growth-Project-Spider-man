package be.kdg.reflection;

import java.lang.annotation.Annotation;
import java.lang.reflect.*;


public class ReflectionTools {
    //introspection en de klasse analyseert die als parameter binnenkomt (aClass)
    public static void ClassAnalysis(Class<?>... classes){
        for(Class<?> aClass : classes) {
            System.out.printf("\n\nAnalyse van de klasse: %s\n===============================================", aClass.getSimpleName());
            System.out.printf("\nFully qualified name : %s", aClass.getName());
            System.out.printf("\nNaam van de superklasse: %s", aClass.getSuperclass().getSimpleName());
            System.out.printf("\nNaam van de package : %s", aClass.getPackage());

            StringBuilder s = new StringBuilder();
            Class<?>[] interfaces = aClass.getInterfaces();
            for (Class<?> anInterface : interfaces) {
                s.append(anInterface.getSimpleName());
            }
            System.out.printf("\nInterfaces: %s", s);

            Constructor[] constructors = aClass.getConstructors();
            s.setLength(0);
            for (Constructor constructor : constructors) {
                s.append("\n\t\t").append(constructor);
            }
            System.out.print("\nConstuctors : " + s);

            Field[] fields = aClass.getDeclaredFields();
            s.setLength(0);
            for (Field field : fields) {
                s.append(field.getName()).append("(").append(field.getType().getSimpleName()).append(") ");
            }
            System.out.printf("\nattributen\t\t: %s", s);

            Method[] methods = aClass.getDeclaredMethods();
            s.setLength(0);
            for (Method method : methods) {
                if (method.getName().startsWith("get")) {
                    s.append(method.getName()).append(" ");
                }
            }
            System.out.printf("\ngetters\t\t\t: %s", s);

            s.setLength(0);
            for (Method method : methods) {
                if (method.getName().startsWith("set")) {
                    s.append(method.getName()).append(" ");
                }
            }
            System.out.printf("\nsetters\t\t\t: %s", s);

            s.setLength(0);
            for (Method method : methods) {
                if (!method.getName().startsWith("get") && !method.getName().startsWith("set")) {
                    s.append(method.getName()).append(" ");
                }
            }
            System.out.printf("\nandere methoden : %s", s);
        }
    }

    public static Object runAnnotated (Class<?> aclass) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        // Create an instance of the class
        Constructor constructor = aclass.getDeclaredConstructor();
        Object object = constructor.newInstance();

        // Get all methods, including those from the superclass
        Method[] methods = aclass.getMethods(); //was eerst getDeclaredMethods maar omdat alle geannoteerde methods in de superklasse staan heb ik het naar getMethods aangepast

        // Iterate over methods and invoke annotated methods with a String parameter
        for (Method method : methods) {
            Annotation annotation = method.getAnnotation(CanRun.class);
            if(method.isAnnotationPresent(CanRun.class)){
                String annotationValue = ((CanRun) annotation).value();
                if(method.getParameterTypes()[0] == String.class){
                    method.invoke(object, annotationValue);
                }
            }
        }
        return object;
    }
}
