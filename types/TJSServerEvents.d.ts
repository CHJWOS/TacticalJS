declare class TJSServerEvents {
    static throwableIndexLoad(event: ThrowableIndexLoadEvent): void
    static meleeIndexLoad(event: MeleeIndexLoadEvent): void
    static consumableIndexLoad(event: ConsumableIndexLoadEvent): void
    static meleeAttack(event: MeleeAttackEvent): void
    static throwableThrow(event: ThrowableThrowEvent): void
}

type ResourceLocation = unknown

interface MeleeAction {
    readonly id: 'attack_left' | 'attack_right' | string
    readonly name: string
}

interface AbstractIndexLoadEvent {
    readonly id: ResourceLocation
    json: string
}

interface ThrowableIndexLoadEvent extends AbstractIndexLoadEvent {
    removeThrowable(): void
}

interface MeleeIndexLoadEvent extends AbstractIndexLoadEvent {
    removeMelee(): void
}

interface ConsumableIndexLoadEvent extends AbstractIndexLoadEvent {
    removeConsumable(): void
}

interface AbstractEquipmentInteractEvent {
    readonly entity: any
    readonly equipment: any
    readonly equipmentId: ResourceLocation | null
    cancel(): void
}

interface MeleeAttackEvent extends AbstractEquipmentInteractEvent {
    readonly action: MeleeAction
    readonly combo: number
    readonly rawTargets: any[]
    cancelAttack(): void
}

interface ThrowableThrowEvent extends AbstractEquipmentInteractEvent {
    readonly world: any
    readonly index: any
    cancelThrow(): void
}
