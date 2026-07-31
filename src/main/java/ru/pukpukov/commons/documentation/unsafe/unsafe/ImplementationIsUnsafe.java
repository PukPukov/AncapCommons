package ru.pukpukov.commons.documentation.unsafe.unsafe;

/**
 * Бездумная реализация этого интерфейса может нарушить гарантии безопасности. Любая реализация требует аннотации @Safe с объяснением, почему она безопасна, либо
 * переноса небезопасности на уровень ниже.
 */
public @interface ImplementationIsUnsafe {}