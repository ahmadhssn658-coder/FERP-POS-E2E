package FERP.customlisteners;

import org.testng.IAnnotationTransformer;

import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class RetryTransformer implements IAnnotationTransformer {

    @Override
    public void transform(ITestAnnotation annotation,
                          Class testClass,
                          Constructor testConstructor,
                          Method testMethod) {

        // 🎯 1. الحماية من الـ NullPointerException
        if (testMethod != null) {
            // 🎯 2. تعيين الـ RetryAnalyzer فقط إذا لم يكن محدداً بشكل يدوي على التست
            if (annotation.getRetryAnalyzerClass() == null) {
                annotation.setRetryAnalyzer(RetryAnalyzer.class);
            }
        }
    }
}