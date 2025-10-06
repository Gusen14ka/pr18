
public class A {
    // Инициализация при объявлениии
    public final int a = 10;
}

// Инициализация в конструкторе
public class A{
    public final int a;

    public A(int val){
        a = val;
    }
}

// Инициализация в инициализаторе экземпляра
public class A{
    public final int a;

    {
        a = 11;
    }
}