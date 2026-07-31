package ru.pukpukov.commons.documentation.unsafe.unsafe;

/**
 * Бездумная инстанциация данного класса может нарушить гарантии безопасности. Любая инстанциация требует аннотации @Safe с объяснением, почему она безопасна, либо
 * переноса небезопасности на уровень ниже.
 */
public @interface InstantiationIsUnsafe {}