db = db.getSiblingDB('animal_shop');
db.createUser({
    user: 'user',
    pwd: '8912',
    roles: [{ role: 'readWrite', db: 'animal_shop' }]
});