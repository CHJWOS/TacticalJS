declare class TacticalJSEvents {
    static meleeIndexLoad(event: MeleeIndexLoadEvent): void
}

type ResourceLocation = any

interface AbstractIndexLoadEvent {
    getId(): ResourceLocation
    getJson(): string
    getStdJson(): string
    setJson(json: string): void
}

interface MeleeIndexLoadEvent extends AbstractIndexLoadEvent {

    removeMelee(): void

}

interface ThrowableIndexLoadEvent extends AbstractIndexLoadEvent {

    removeThrowable(): void

}

interface ConsumableIndexLoadEvent extends AbstractIndexLoadEvent {
    removeConsumable(): void
}