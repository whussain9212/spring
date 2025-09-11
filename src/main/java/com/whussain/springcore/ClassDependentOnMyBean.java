package com.whussain.springcore;

public class ClassDependentOnMyBean {
    MyBean myBean;

    public ClassDependentOnMyBean() {
    }

    public MyBean getMyBean() {
        return myBean;
    }

    public void setMyBean(MyBean myBean) {
        this.myBean = myBean;
    }

    public ClassDependentOnMyBean(MyBean myBean) {
        this.myBean = myBean;
    }

    @Override
    public String toString() {
        return "ClassDependentOnMyBean{" +
                "myBean=" + myBean +
                '}';
    }
}
