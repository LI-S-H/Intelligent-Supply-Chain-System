local key = KEYS[1]
local num = redis.call('INCR', key)

if num == 1 then
    redis.call('EXPIRE', key, 86400)
end

return num