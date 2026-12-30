package com.Admin.corsewasky;

class i implements Runnable {
    final /* synthetic */ k a;
    private final /* synthetic */ Runnable[] b;

    i(k kVar, Runnable[] runnableArr) {
        this.a = kVar;
        this.b = runnableArr;
    }

    public void run() {
        Runnable runnable = this.b[0];
        if (runnable != null) {
            runnable.run();
        }
    }
}
