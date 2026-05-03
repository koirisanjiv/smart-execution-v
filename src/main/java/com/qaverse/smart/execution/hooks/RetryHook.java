package com.qaverse.smart.execution.hooks;

import com.qaverse.smart.core.context.TestContext;
import com.qaverse.smart.core.hooks.HookOrder;
import com.qaverse.smart.core.hooks.TestHook;

public class RetryHook implements TestHook {

    private static final int MAX_RETRY = 1;

    @Override
    public void onFailure(TestContext context, Throwable t) {

        Integer retryCount = context.get("retryCount");

        if (retryCount == null) {
            retryCount = 0;
        }

        if (retryCount < MAX_RETRY) {

            retryCount++;
            context.set("retryCount", retryCount);
            context.set("retryRequired", true);

            System.out.println("🔁 Retrying test: " + context.getTestName() +
                    " | Attempt: " + retryCount);

        } else {
            context.set("retryRequired", false);
        }
    }

    @Override
    public int order() {
        return HookOrder.RETRY; // 👈 define this constant
    }
}