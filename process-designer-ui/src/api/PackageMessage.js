
export function packageMessage(messageId,data,messageAuth) {
    let auth = messageAuth || {}
    return {
        id: messageId,
        messageAuth: {
            tenant: 'tenant_itxinfei',
            ...auth
        },
        palyload: data
    }
}
