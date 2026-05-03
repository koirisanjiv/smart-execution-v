package com.qaverse.smart.execution.hooks;

import com.qaverse.smart.config.resolver.ConfigManager;
import com.qaverse.smart.core.context.TestContext;
import com.qaverse.smart.core.hooks.HookOrder;
import com.qaverse.smart.core.hooks.TestHook;

public class ConfigInitializer implements TestHook {

    @Override
    public void beforeSuite(TestContext context) {
        ConfigManager.load(); // you must implement this if not already
        System.out.println("✅ Config Initialized");
    }

    @Override
    public int order() {
        return HookOrder.CONFIG; // ensure this runs first
    }
}