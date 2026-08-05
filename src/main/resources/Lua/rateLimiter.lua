local currentCount = tonumber(redis.call('GET', KEYS[1]) or '0')
local requestLimit = tonumber(ARGV[1])
local windowDurationInMilliseconds = tonumber(ARGV[2])

if currentCount >= requestLimit then
    return 0
end

local updatedCount = redis.call('INCR', KEYS[1])

if updatedCount == 1 then
    redis.call('PEXPIRE', KEYS[1], windowDurationInMilliseconds)
end

return 1